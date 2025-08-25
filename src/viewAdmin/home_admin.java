package viewAdmin;

import java.awt.Color;
import javax.swing.JOptionPane;
import view.info_user;

/**
 *
 * @author ASUS
 */
public class home_admin extends javax.swing.JFrame {

    private boolean isDropdownVisible = false;
    private boolean isDropdownVisibleFitrah = false;
    private boolean isDropdownVisibleMal = false;
    private boolean isDropdownVisibleNisabEmas = false;
    private boolean isDropdownVisibleNisabHewan = false;
    private boolean isDropdownVisibleNisabPertanian = false;
    private int defaultAboutUsY;

    public home_admin() {
        initComponents();
        hideZakatPanels();
        hideZakatFitrahPanels();
        hideZakatMalPanels();
        hideNisabEmasPanels();
        hideNisabHewanPanels();
        hideNisabPertanianPanels();
        defaultAboutUsY = history.getY(); // simpan posisi default
    }

    private void hideZakatPanels() {
        zakat_fitrah.setVisible(false);
        zakat_mal.setVisible(false);
    }

    private void hideZakatFitrahPanels() {
        beras.setVisible(false);
    }

    private void hideZakatMalPanels() {
        nisab_emas.setVisible(false);
        nisab_hewan.setVisible(false);
        nisab_pertanian.setVisible(false);
    }

    private void hideNisabEmasPanels() {
        zakat_emasperak.setVisible(false);
        zakat_penghasilan.setVisible(false);
        zakat_perdagangan.setVisible(false);
    }

    private void hideNisabHewanPanels() {
        zakat_peternakan.setVisible(false);
    }

    private void hideNisabPertanianPanels() {
        zakat_gandum.setVisible(false);
        zakat_kurmaanggur.setVisible(false);
    }

    private void toggleDropdown() {
        if (isDropdownVisible) {
            hideZakatPanels();
            hideZakatFitrahPanels();
            hideZakatMalPanels();
            hideNisabEmasPanels();
            hideNisabHewanPanels();
            hideNisabPertanianPanels();

        } else {
            zakat_fitrah.setVisible(true);
            zakat_mal.setVisible(true);
            updateAboutUsPosition();
        }
        isDropdownVisible = !isDropdownVisible;
    }

    private void toggleDropdownFitrah() {
        if (isDropdownVisibleFitrah) {
            hideZakatFitrahPanels();
        } else {
            beras.setVisible(true);
            updateAboutUsPosition();
        }
        isDropdownVisibleFitrah = !isDropdownVisibleFitrah;
    }

    private void toggleDropdownMal() {
        if (isDropdownVisibleMal) {
            hideZakatMalPanels();
            hideNisabEmasPanels();
            hideNisabHewanPanels();
        } else {
            nisab_emas.setVisible(true);
            nisab_hewan.setVisible(true);
            nisab_pertanian.setVisible(true);
            updateAboutUsPosition();
        }
        isDropdownVisibleMal = !isDropdownVisibleMal;
    }

    private void toggleDropdownNisabEmas() {
        if (isDropdownVisibleNisabEmas) {
            hideNisabEmasPanels();
        } else {
            zakat_emasperak.setVisible(true);
            zakat_penghasilan.setVisible(true);
            zakat_perdagangan.setVisible(true);
            updateAboutUsPosition();
        }
        isDropdownVisibleNisabEmas = !isDropdownVisibleNisabEmas;
    }

    private void toggleDropdownNisabHewan() {
        if (isDropdownVisibleNisabHewan) {
            hideNisabHewanPanels();
        } else {
            zakat_peternakan.setVisible(true);
            updateAboutUsPosition();
        }
        isDropdownVisibleNisabHewan = !isDropdownVisibleNisabHewan;
    }

    private void toggleDropdownNisabPertanian() {
        if (isDropdownVisibleNisabPertanian) {
            hideNisabPertanianPanels();
        } else {
            zakat_gandum.setVisible(true);
            zakat_kurmaanggur.setVisible(true);
            updateAboutUsPosition();
        }
        isDropdownVisibleNisabPertanian = !isDropdownVisibleNisabPertanian;
    }

    private void updateAboutUsPosition() {
        int offset = 0;

        if (zakat_fitrah.isVisible()) {
            offset += 100; // misal 100 tinggi panel zakat_fitrah
        }

        if (zakat_mal.isVisible()) {
            offset += 100; // misal 100 tinggi panel zakat_mal
        }

        if (beras.isVisible()) {
            offset += 50; // tinggi panel beras
        }

        if (nisab_emas.isVisible()) {
            offset += 50;
        }

        if (nisab_hewan.isVisible()) {
            offset += 50;
        }

        if (nisab_pertanian.isVisible()) {
            offset += 50;
        }
        // Set posisi awal about_us misal 400 (default posisi)
        int defaultY = 400;
        history.setLocation(history.getX(), defaultY + offset);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sidebar = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        logo = new javax.swing.JLabel();
        nama_logo = new javax.swing.JLabel();
        dashboard = new javax.swing.JPanel();
        color_dashboard = new javax.swing.JPanel();
        icon_dashboard = new javax.swing.JLabel();
        nama_dashboard = new javax.swing.JLabel();
        hitung_zakat = new javax.swing.JPanel();
        color_hitung_zakat = new javax.swing.JPanel();
        icon_hitung_zakat = new javax.swing.JLabel();
        nama_hitung_zakat = new javax.swing.JLabel();
        zakat_fitrah = new javax.swing.JPanel();
        color_zakat_fitrah = new javax.swing.JPanel();
        icon_zakat_fitrah = new javax.swing.JLabel();
        nama_zakat_fitrah = new javax.swing.JLabel();
        beras = new javax.swing.JPanel();
        color_beras = new javax.swing.JPanel();
        icon_beras = new javax.swing.JLabel();
        nama_beras = new javax.swing.JLabel();
        zakat_mal = new javax.swing.JPanel();
        color_zakat_mal = new javax.swing.JPanel();
        icon_zakat_mal = new javax.swing.JLabel();
        nama_zakat_mal = new javax.swing.JLabel();
        nisab_emas = new javax.swing.JPanel();
        color_nisab_emas = new javax.swing.JPanel();
        icon_nisab_emas = new javax.swing.JLabel();
        nama_nisab_emas = new javax.swing.JLabel();
        zakat_emasperak = new javax.swing.JPanel();
        color_nisab_pertanian1 = new javax.swing.JPanel();
        icon_nisab_pertanian1 = new javax.swing.JLabel();
        nama_nisab_pertanian1 = new javax.swing.JLabel();
        zakat_penghasilan = new javax.swing.JPanel();
        color_nisab_pertanian2 = new javax.swing.JPanel();
        icon_nisab_pertanian2 = new javax.swing.JLabel();
        nama_nisab_pertanian2 = new javax.swing.JLabel();
        zakat_perdagangan = new javax.swing.JPanel();
        color_nisab_pertanian3 = new javax.swing.JPanel();
        icon_nisab_pertanian3 = new javax.swing.JLabel();
        nama_nisab_pertanian3 = new javax.swing.JLabel();
        nisab_hewan = new javax.swing.JPanel();
        color_nisab_hewan = new javax.swing.JPanel();
        icon_nisab_hewan = new javax.swing.JLabel();
        nama_nisab_hewan = new javax.swing.JLabel();
        zakat_peternakan = new javax.swing.JPanel();
        color_nisab_hewan1 = new javax.swing.JPanel();
        icon_nisab_hewan1 = new javax.swing.JLabel();
        nama_nisab_hewan1 = new javax.swing.JLabel();
        nisab_pertanian = new javax.swing.JPanel();
        color_nisab_pertanian = new javax.swing.JPanel();
        icon_nisab_pertanian = new javax.swing.JLabel();
        nama_nisab_pertanian = new javax.swing.JLabel();
        zakat_gandum = new javax.swing.JPanel();
        color_nisab_pertanian4 = new javax.swing.JPanel();
        icon_nisab_pertanian4 = new javax.swing.JLabel();
        nama_nisab_pertanian4 = new javax.swing.JLabel();
        zakat_kurmaanggur = new javax.swing.JPanel();
        color_nisab_pertanian5 = new javax.swing.JPanel();
        icon_nisab_pertanian5 = new javax.swing.JLabel();
        nama_nisab_pertanian5 = new javax.swing.JLabel();
        history = new javax.swing.JPanel();
        color_about_us = new javax.swing.JPanel();
        icon_about_us = new javax.swing.JLabel();
        nama_about_us = new javax.swing.JLabel();
        about_us1 = new javax.swing.JPanel();
        color_about_us1 = new javax.swing.JPanel();
        icon_about_us1 = new javax.swing.JLabel();
        nama_about_us1 = new javax.swing.JLabel();
        lapisan = new javax.swing.JPanel();
        jPanelGradient1 = new panelgradient.jPanelGradient();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        dasar = new javax.swing.JPanel();
        menu = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        sidebar.setBackground(new java.awt.Color(243, 254, 184));

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 11)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(153, 153, 153));
        jLabel2.setText("LIST MENU");

        nama_logo.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        nama_logo.setForeground(new java.awt.Color(213, 171, 85));
        nama_logo.setText("Zakatun Helper");

        dashboard.setBackground(new java.awt.Color(243, 254, 184));
        dashboard.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                dashboardMouseEntered(evt);
            }
        });

        color_dashboard.setBackground(new java.awt.Color(243, 254, 184));

        javax.swing.GroupLayout color_dashboardLayout = new javax.swing.GroupLayout(color_dashboard);
        color_dashboard.setLayout(color_dashboardLayout);
        color_dashboardLayout.setHorizontalGroup(
            color_dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        color_dashboardLayout.setVerticalGroup(
            color_dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        icon_dashboard.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/logo_dashboard.png"))); // NOI18N

        nama_dashboard.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nama_dashboard.setForeground(new java.awt.Color(153, 153, 153));
        nama_dashboard.setText("Dashboard");
        nama_dashboard.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nama_dashboardMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nama_dashboardMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nama_dashboardMouseExited(evt);
            }
        });

        javax.swing.GroupLayout dashboardLayout = new javax.swing.GroupLayout(dashboard);
        dashboard.setLayout(dashboardLayout);
        dashboardLayout.setHorizontalGroup(
            dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dashboardLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(color_dashboard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(icon_dashboard)
                .addGap(18, 18, 18)
                .addComponent(nama_dashboard)
                .addContainerGap(161, Short.MAX_VALUE))
        );
        dashboardLayout.setVerticalGroup(
            dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dashboardLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(color_dashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(icon_dashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nama_dashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        hitung_zakat.setBackground(new java.awt.Color(243, 254, 184));
        hitung_zakat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                hitung_zakatMouseClicked(evt);
            }
        });

        color_hitung_zakat.setBackground(new java.awt.Color(243, 254, 184));

        javax.swing.GroupLayout color_hitung_zakatLayout = new javax.swing.GroupLayout(color_hitung_zakat);
        color_hitung_zakat.setLayout(color_hitung_zakatLayout);
        color_hitung_zakatLayout.setHorizontalGroup(
            color_hitung_zakatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        color_hitung_zakatLayout.setVerticalGroup(
            color_hitung_zakatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        icon_hitung_zakat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/logo_zakat.png"))); // NOI18N

        nama_hitung_zakat.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nama_hitung_zakat.setForeground(new java.awt.Color(153, 153, 153));
        nama_hitung_zakat.setText("Hitung Zakat");
        nama_hitung_zakat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nama_hitung_zakatMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nama_hitung_zakatMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nama_hitung_zakatMouseExited(evt);
            }
        });

        zakat_fitrah.setBackground(new java.awt.Color(243, 254, 184));
        zakat_fitrah.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                zakat_fitrahMouseClicked(evt);
            }
        });

        color_zakat_fitrah.setBackground(new java.awt.Color(243, 254, 184));

        javax.swing.GroupLayout color_zakat_fitrahLayout = new javax.swing.GroupLayout(color_zakat_fitrah);
        color_zakat_fitrah.setLayout(color_zakat_fitrahLayout);
        color_zakat_fitrahLayout.setHorizontalGroup(
            color_zakat_fitrahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        color_zakat_fitrahLayout.setVerticalGroup(
            color_zakat_fitrahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        icon_zakat_fitrah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/sustainable-agriculture (1).png"))); // NOI18N

        nama_zakat_fitrah.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nama_zakat_fitrah.setForeground(new java.awt.Color(153, 153, 153));
        nama_zakat_fitrah.setText("Zakat Fitrah");
        nama_zakat_fitrah.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nama_zakat_fitrahMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nama_zakat_fitrahMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nama_zakat_fitrahMouseExited(evt);
            }
        });

        beras.setBackground(new java.awt.Color(243, 254, 184));

        color_beras.setBackground(new java.awt.Color(243, 254, 184));

        javax.swing.GroupLayout color_berasLayout = new javax.swing.GroupLayout(color_beras);
        color_beras.setLayout(color_berasLayout);
        color_berasLayout.setHorizontalGroup(
            color_berasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        color_berasLayout.setVerticalGroup(
            color_berasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        icon_beras.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/logo_zakat.png"))); // NOI18N

        nama_beras.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nama_beras.setForeground(new java.awt.Color(153, 153, 153));
        nama_beras.setText("Beras");
        nama_beras.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nama_berasMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nama_berasMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nama_berasMouseExited(evt);
            }
        });

        javax.swing.GroupLayout berasLayout = new javax.swing.GroupLayout(beras);
        beras.setLayout(berasLayout);
        berasLayout.setHorizontalGroup(
            berasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(berasLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addComponent(color_beras, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(icon_beras, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(nama_beras)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        berasLayout.setVerticalGroup(
            berasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(berasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(berasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(icon_beras, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(color_beras, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nama_beras, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout zakat_fitrahLayout = new javax.swing.GroupLayout(zakat_fitrah);
        zakat_fitrah.setLayout(zakat_fitrahLayout);
        zakat_fitrahLayout.setHorizontalGroup(
            zakat_fitrahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(zakat_fitrahLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(zakat_fitrahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(zakat_fitrahLayout.createSequentialGroup()
                        .addComponent(color_zakat_fitrah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(icon_zakat_fitrah, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(nama_zakat_fitrah)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(beras, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        zakat_fitrahLayout.setVerticalGroup(
            zakat_fitrahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(zakat_fitrahLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(zakat_fitrahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(icon_zakat_fitrah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(color_zakat_fitrah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nama_zakat_fitrah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(beras, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        zakat_mal.setBackground(new java.awt.Color(243, 254, 184));
        zakat_mal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                zakat_malMouseClicked(evt);
            }
        });

        color_zakat_mal.setBackground(new java.awt.Color(243, 254, 184));

        javax.swing.GroupLayout color_zakat_malLayout = new javax.swing.GroupLayout(color_zakat_mal);
        color_zakat_mal.setLayout(color_zakat_malLayout);
        color_zakat_malLayout.setHorizontalGroup(
            color_zakat_malLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        color_zakat_malLayout.setVerticalGroup(
            color_zakat_malLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        icon_zakat_mal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/cash-on-delivery.png"))); // NOI18N

        nama_zakat_mal.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nama_zakat_mal.setForeground(new java.awt.Color(153, 153, 153));
        nama_zakat_mal.setText("Zakat Mal");
        nama_zakat_mal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nama_zakat_malMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nama_zakat_malMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nama_zakat_malMouseExited(evt);
            }
        });

        nisab_emas.setBackground(new java.awt.Color(243, 254, 184));
        nisab_emas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nisab_emasMouseClicked(evt);
            }
        });

        color_nisab_emas.setBackground(new java.awt.Color(243, 254, 184));

        javax.swing.GroupLayout color_nisab_emasLayout = new javax.swing.GroupLayout(color_nisab_emas);
        color_nisab_emas.setLayout(color_nisab_emasLayout);
        color_nisab_emasLayout.setHorizontalGroup(
            color_nisab_emasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        color_nisab_emasLayout.setVerticalGroup(
            color_nisab_emasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        icon_nisab_emas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/gold-ingot.png"))); // NOI18N

        nama_nisab_emas.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nama_nisab_emas.setForeground(new java.awt.Color(153, 153, 153));
        nama_nisab_emas.setText("Berdasarkan Nisab Emas");
        nama_nisab_emas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nama_nisab_emasMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nama_nisab_emasMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nama_nisab_emasMouseExited(evt);
            }
        });

        zakat_emasperak.setBackground(new java.awt.Color(243, 254, 184));

        color_nisab_pertanian1.setBackground(new java.awt.Color(243, 254, 184));

        javax.swing.GroupLayout color_nisab_pertanian1Layout = new javax.swing.GroupLayout(color_nisab_pertanian1);
        color_nisab_pertanian1.setLayout(color_nisab_pertanian1Layout);
        color_nisab_pertanian1Layout.setHorizontalGroup(
            color_nisab_pertanian1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        color_nisab_pertanian1Layout.setVerticalGroup(
            color_nisab_pertanian1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        icon_nisab_pertanian1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/gold-ingot.png"))); // NOI18N

        nama_nisab_pertanian1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nama_nisab_pertanian1.setForeground(new java.awt.Color(153, 153, 153));
        nama_nisab_pertanian1.setText("Zakat Emas dan Perak");
        nama_nisab_pertanian1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanian1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanian1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanian1MouseExited(evt);
            }
        });

        zakat_penghasilan.setBackground(new java.awt.Color(243, 254, 184));

        color_nisab_pertanian2.setBackground(new java.awt.Color(243, 254, 184));

        javax.swing.GroupLayout color_nisab_pertanian2Layout = new javax.swing.GroupLayout(color_nisab_pertanian2);
        color_nisab_pertanian2.setLayout(color_nisab_pertanian2Layout);
        color_nisab_pertanian2Layout.setHorizontalGroup(
            color_nisab_pertanian2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        color_nisab_pertanian2Layout.setVerticalGroup(
            color_nisab_pertanian2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        icon_nisab_pertanian2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/gold-ingot.png"))); // NOI18N

        nama_nisab_pertanian2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nama_nisab_pertanian2.setForeground(new java.awt.Color(153, 153, 153));
        nama_nisab_pertanian2.setText("Zakat Penghasilan");
        nama_nisab_pertanian2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanian2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanian2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanian2MouseExited(evt);
            }
        });

        zakat_perdagangan.setBackground(new java.awt.Color(243, 254, 184));

        color_nisab_pertanian3.setBackground(new java.awt.Color(243, 254, 184));

        javax.swing.GroupLayout color_nisab_pertanian3Layout = new javax.swing.GroupLayout(color_nisab_pertanian3);
        color_nisab_pertanian3.setLayout(color_nisab_pertanian3Layout);
        color_nisab_pertanian3Layout.setHorizontalGroup(
            color_nisab_pertanian3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        color_nisab_pertanian3Layout.setVerticalGroup(
            color_nisab_pertanian3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        icon_nisab_pertanian3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/gold-ingot.png"))); // NOI18N

        nama_nisab_pertanian3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nama_nisab_pertanian3.setForeground(new java.awt.Color(153, 153, 153));
        nama_nisab_pertanian3.setText("Zakat Perdagangan");
        nama_nisab_pertanian3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanian3MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanian3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanian3MouseExited(evt);
            }
        });

        javax.swing.GroupLayout zakat_perdaganganLayout = new javax.swing.GroupLayout(zakat_perdagangan);
        zakat_perdagangan.setLayout(zakat_perdaganganLayout);
        zakat_perdaganganLayout.setHorizontalGroup(
            zakat_perdaganganLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(zakat_perdaganganLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(color_nisab_pertanian3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(icon_nisab_pertanian3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(nama_nisab_pertanian3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        zakat_perdaganganLayout.setVerticalGroup(
            zakat_perdaganganLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(zakat_perdaganganLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(zakat_perdaganganLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(icon_nisab_pertanian3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(color_nisab_pertanian3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nama_nisab_pertanian3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout zakat_penghasilanLayout = new javax.swing.GroupLayout(zakat_penghasilan);
        zakat_penghasilan.setLayout(zakat_penghasilanLayout);
        zakat_penghasilanLayout.setHorizontalGroup(
            zakat_penghasilanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(zakat_penghasilanLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(color_nisab_pertanian2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(icon_nisab_pertanian2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(nama_nisab_pertanian2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(zakat_penghasilanLayout.createSequentialGroup()
                .addComponent(zakat_perdagangan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 13, Short.MAX_VALUE))
        );
        zakat_penghasilanLayout.setVerticalGroup(
            zakat_penghasilanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(zakat_penghasilanLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(zakat_penghasilanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(icon_nisab_pertanian2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(color_nisab_pertanian2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nama_nisab_pertanian2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(zakat_perdagangan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout zakat_emasperakLayout = new javax.swing.GroupLayout(zakat_emasperak);
        zakat_emasperak.setLayout(zakat_emasperakLayout);
        zakat_emasperakLayout.setHorizontalGroup(
            zakat_emasperakLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(zakat_emasperakLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(color_nisab_pertanian1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(icon_nisab_pertanian1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(nama_nisab_pertanian1)
                .addContainerGap(30, Short.MAX_VALUE))
            .addGroup(zakat_emasperakLayout.createSequentialGroup()
                .addComponent(zakat_penghasilan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        zakat_emasperakLayout.setVerticalGroup(
            zakat_emasperakLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(zakat_emasperakLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(zakat_emasperakLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(icon_nisab_pertanian1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(color_nisab_pertanian1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nama_nisab_pertanian1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(zakat_penghasilan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout nisab_emasLayout = new javax.swing.GroupLayout(nisab_emas);
        nisab_emas.setLayout(nisab_emasLayout);
        nisab_emasLayout.setHorizontalGroup(
            nisab_emasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nisab_emasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(color_nisab_emas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(nisab_emasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(zakat_emasperak, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(nisab_emasLayout.createSequentialGroup()
                        .addComponent(icon_nisab_emas, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(nama_nisab_emas)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        nisab_emasLayout.setVerticalGroup(
            nisab_emasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nisab_emasLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(nisab_emasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(icon_nisab_emas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(color_nisab_emas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nama_nisab_emas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(zakat_emasperak, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout zakat_malLayout = new javax.swing.GroupLayout(zakat_mal);
        zakat_mal.setLayout(zakat_malLayout);
        zakat_malLayout.setHorizontalGroup(
            zakat_malLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(zakat_malLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(color_zakat_mal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(icon_zakat_mal, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(nama_zakat_mal)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(nisab_emas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        zakat_malLayout.setVerticalGroup(
            zakat_malLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(zakat_malLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(zakat_malLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(icon_zakat_mal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(color_zakat_mal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nama_zakat_mal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nisab_emas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        nisab_hewan.setBackground(new java.awt.Color(243, 254, 184));

        color_nisab_hewan.setBackground(new java.awt.Color(243, 254, 184));

        javax.swing.GroupLayout color_nisab_hewanLayout = new javax.swing.GroupLayout(color_nisab_hewan);
        color_nisab_hewan.setLayout(color_nisab_hewanLayout);
        color_nisab_hewanLayout.setHorizontalGroup(
            color_nisab_hewanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        color_nisab_hewanLayout.setVerticalGroup(
            color_nisab_hewanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        icon_nisab_hewan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/paw.png"))); // NOI18N

        nama_nisab_hewan.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nama_nisab_hewan.setForeground(new java.awt.Color(153, 153, 153));
        nama_nisab_hewan.setText("Berdasarkan Nisab Hewan");
        nama_nisab_hewan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nama_nisab_hewanMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nama_nisab_hewanMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nama_nisab_hewanMouseExited(evt);
            }
        });

        zakat_peternakan.setBackground(new java.awt.Color(243, 254, 184));

        color_nisab_hewan1.setBackground(new java.awt.Color(243, 254, 184));

        javax.swing.GroupLayout color_nisab_hewan1Layout = new javax.swing.GroupLayout(color_nisab_hewan1);
        color_nisab_hewan1.setLayout(color_nisab_hewan1Layout);
        color_nisab_hewan1Layout.setHorizontalGroup(
            color_nisab_hewan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        color_nisab_hewan1Layout.setVerticalGroup(
            color_nisab_hewan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        icon_nisab_hewan1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/paw.png"))); // NOI18N

        nama_nisab_hewan1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nama_nisab_hewan1.setForeground(new java.awt.Color(153, 153, 153));
        nama_nisab_hewan1.setText("Zakat Peternakan");
        nama_nisab_hewan1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nama_nisab_hewan1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nama_nisab_hewan1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nama_nisab_hewan1MouseExited(evt);
            }
        });

        javax.swing.GroupLayout zakat_peternakanLayout = new javax.swing.GroupLayout(zakat_peternakan);
        zakat_peternakan.setLayout(zakat_peternakanLayout);
        zakat_peternakanLayout.setHorizontalGroup(
            zakat_peternakanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(zakat_peternakanLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(color_nisab_hewan1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(icon_nisab_hewan1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(nama_nisab_hewan1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        zakat_peternakanLayout.setVerticalGroup(
            zakat_peternakanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(zakat_peternakanLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(zakat_peternakanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(icon_nisab_hewan1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(color_nisab_hewan1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nama_nisab_hewan1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout nisab_hewanLayout = new javax.swing.GroupLayout(nisab_hewan);
        nisab_hewan.setLayout(nisab_hewanLayout);
        nisab_hewanLayout.setHorizontalGroup(
            nisab_hewanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nisab_hewanLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(color_nisab_hewan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(nisab_hewanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(zakat_peternakan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(nisab_hewanLayout.createSequentialGroup()
                        .addComponent(icon_nisab_hewan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(nama_nisab_hewan)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        nisab_hewanLayout.setVerticalGroup(
            nisab_hewanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nisab_hewanLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(nisab_hewanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(icon_nisab_hewan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(color_nisab_hewan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nama_nisab_hewan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(zakat_peternakan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        nisab_pertanian.setBackground(new java.awt.Color(243, 254, 184));

        color_nisab_pertanian.setBackground(new java.awt.Color(243, 254, 184));

        javax.swing.GroupLayout color_nisab_pertanianLayout = new javax.swing.GroupLayout(color_nisab_pertanian);
        color_nisab_pertanian.setLayout(color_nisab_pertanianLayout);
        color_nisab_pertanianLayout.setHorizontalGroup(
            color_nisab_pertanianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        color_nisab_pertanianLayout.setVerticalGroup(
            color_nisab_pertanianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        icon_nisab_pertanian.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/sustainable-agriculture (1).png"))); // NOI18N

        nama_nisab_pertanian.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nama_nisab_pertanian.setForeground(new java.awt.Color(153, 153, 153));
        nama_nisab_pertanian.setText("Berdasarkan Nisab Pertanian");
        nama_nisab_pertanian.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanianMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanianMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanianMouseExited(evt);
            }
        });

        zakat_gandum.setBackground(new java.awt.Color(243, 254, 184));

        color_nisab_pertanian4.setBackground(new java.awt.Color(243, 254, 184));

        javax.swing.GroupLayout color_nisab_pertanian4Layout = new javax.swing.GroupLayout(color_nisab_pertanian4);
        color_nisab_pertanian4.setLayout(color_nisab_pertanian4Layout);
        color_nisab_pertanian4Layout.setHorizontalGroup(
            color_nisab_pertanian4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        color_nisab_pertanian4Layout.setVerticalGroup(
            color_nisab_pertanian4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        icon_nisab_pertanian4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/sustainable-agriculture (1).png"))); // NOI18N

        nama_nisab_pertanian4.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nama_nisab_pertanian4.setForeground(new java.awt.Color(153, 153, 153));
        nama_nisab_pertanian4.setText("Zakat Gandum");
        nama_nisab_pertanian4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanian4MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanian4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanian4MouseExited(evt);
            }
        });

        javax.swing.GroupLayout zakat_gandumLayout = new javax.swing.GroupLayout(zakat_gandum);
        zakat_gandum.setLayout(zakat_gandumLayout);
        zakat_gandumLayout.setHorizontalGroup(
            zakat_gandumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(zakat_gandumLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(color_nisab_pertanian4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(icon_nisab_pertanian4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(nama_nisab_pertanian4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        zakat_gandumLayout.setVerticalGroup(
            zakat_gandumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(zakat_gandumLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(zakat_gandumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(icon_nisab_pertanian4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(color_nisab_pertanian4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nama_nisab_pertanian4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        zakat_kurmaanggur.setBackground(new java.awt.Color(243, 254, 184));

        color_nisab_pertanian5.setBackground(new java.awt.Color(243, 254, 184));

        javax.swing.GroupLayout color_nisab_pertanian5Layout = new javax.swing.GroupLayout(color_nisab_pertanian5);
        color_nisab_pertanian5.setLayout(color_nisab_pertanian5Layout);
        color_nisab_pertanian5Layout.setHorizontalGroup(
            color_nisab_pertanian5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        color_nisab_pertanian5Layout.setVerticalGroup(
            color_nisab_pertanian5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        icon_nisab_pertanian5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/sustainable-agriculture (1).png"))); // NOI18N

        nama_nisab_pertanian5.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nama_nisab_pertanian5.setForeground(new java.awt.Color(153, 153, 153));
        nama_nisab_pertanian5.setText("Zakat Kurma dan Anggur");
        nama_nisab_pertanian5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanian5MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanian5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nama_nisab_pertanian5MouseExited(evt);
            }
        });

        javax.swing.GroupLayout zakat_kurmaanggurLayout = new javax.swing.GroupLayout(zakat_kurmaanggur);
        zakat_kurmaanggur.setLayout(zakat_kurmaanggurLayout);
        zakat_kurmaanggurLayout.setHorizontalGroup(
            zakat_kurmaanggurLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(zakat_kurmaanggurLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(color_nisab_pertanian5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(icon_nisab_pertanian5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(nama_nisab_pertanian5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        zakat_kurmaanggurLayout.setVerticalGroup(
            zakat_kurmaanggurLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(zakat_kurmaanggurLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(zakat_kurmaanggurLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(icon_nisab_pertanian5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(color_nisab_pertanian5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nama_nisab_pertanian5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout nisab_pertanianLayout = new javax.swing.GroupLayout(nisab_pertanian);
        nisab_pertanian.setLayout(nisab_pertanianLayout);
        nisab_pertanianLayout.setHorizontalGroup(
            nisab_pertanianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nisab_pertanianLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(color_nisab_pertanian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(nisab_pertanianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(zakat_kurmaanggur, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(nisab_pertanianLayout.createSequentialGroup()
                        .addGroup(nisab_pertanianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(nisab_pertanianLayout.createSequentialGroup()
                                .addComponent(icon_nisab_pertanian, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(nama_nisab_pertanian))
                            .addComponent(zakat_gandum, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        nisab_pertanianLayout.setVerticalGroup(
            nisab_pertanianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nisab_pertanianLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(nisab_pertanianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(icon_nisab_pertanian, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(color_nisab_pertanian, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nama_nisab_pertanian, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(zakat_gandum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(zakat_kurmaanggur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        history.setBackground(new java.awt.Color(243, 254, 184));

        color_about_us.setBackground(new java.awt.Color(243, 254, 184));

        javax.swing.GroupLayout color_about_usLayout = new javax.swing.GroupLayout(color_about_us);
        color_about_us.setLayout(color_about_usLayout);
        color_about_usLayout.setHorizontalGroup(
            color_about_usLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        color_about_usLayout.setVerticalGroup(
            color_about_usLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        icon_about_us.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/user.png"))); // NOI18N

        nama_about_us.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nama_about_us.setForeground(new java.awt.Color(153, 153, 153));
        nama_about_us.setText("History");
        nama_about_us.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nama_about_usMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nama_about_usMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nama_about_usMouseExited(evt);
            }
        });

        javax.swing.GroupLayout historyLayout = new javax.swing.GroupLayout(history);
        history.setLayout(historyLayout);
        historyLayout.setHorizontalGroup(
            historyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(historyLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(color_about_us, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(icon_about_us, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(nama_about_us)
                .addContainerGap(181, Short.MAX_VALUE))
        );
        historyLayout.setVerticalGroup(
            historyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(historyLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(historyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(icon_about_us, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(color_about_us, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nama_about_us, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        about_us1.setBackground(new java.awt.Color(243, 254, 184));

        color_about_us1.setBackground(new java.awt.Color(243, 254, 184));

        javax.swing.GroupLayout color_about_us1Layout = new javax.swing.GroupLayout(color_about_us1);
        color_about_us1.setLayout(color_about_us1Layout);
        color_about_us1Layout.setHorizontalGroup(
            color_about_us1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        color_about_us1Layout.setVerticalGroup(
            color_about_us1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        icon_about_us1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/user.png"))); // NOI18N

        nama_about_us1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nama_about_us1.setForeground(new java.awt.Color(153, 153, 153));
        nama_about_us1.setText("About Us");
        nama_about_us1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nama_about_us1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nama_about_us1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nama_about_us1MouseExited(evt);
            }
        });

        javax.swing.GroupLayout about_us1Layout = new javax.swing.GroupLayout(about_us1);
        about_us1.setLayout(about_us1Layout);
        about_us1Layout.setHorizontalGroup(
            about_us1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(about_us1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(color_about_us1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(icon_about_us1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(nama_about_us1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        about_us1Layout.setVerticalGroup(
            about_us1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(about_us1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(about_us1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(icon_about_us1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(color_about_us1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nama_about_us1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout hitung_zakatLayout = new javax.swing.GroupLayout(hitung_zakat);
        hitung_zakat.setLayout(hitung_zakatLayout);
        hitung_zakatLayout.setHorizontalGroup(
            hitung_zakatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(hitung_zakatLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(hitung_zakatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(about_us1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(history, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(zakat_fitrah, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(hitung_zakatLayout.createSequentialGroup()
                        .addGroup(hitung_zakatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(hitung_zakatLayout.createSequentialGroup()
                                .addComponent(color_hitung_zakat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(icon_hitung_zakat, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(nama_hitung_zakat))
                            .addComponent(zakat_mal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(nisab_pertanian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(nisab_hewan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        hitung_zakatLayout.setVerticalGroup(
            hitung_zakatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(hitung_zakatLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(hitung_zakatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(icon_hitung_zakat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(color_hitung_zakat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nama_hitung_zakat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(zakat_fitrah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(zakat_mal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nisab_hewan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nisab_pertanian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(history, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(about_us1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout sidebarLayout = new javax.swing.GroupLayout(sidebar);
        sidebar.setLayout(sidebarLayout);
        sidebarLayout.setHorizontalGroup(
            sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, sidebarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sidebarLayout.createSequentialGroup()
                        .addComponent(logo)
                        .addGap(82, 82, 82)
                        .addComponent(nama_logo))
                    .addComponent(dashboard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(sidebarLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jLabel2))
                    .addComponent(hitung_zakat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        sidebarLayout.setVerticalGroup(
            sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sidebarLayout.createSequentialGroup()
                        .addComponent(logo)
                        .addGap(30, 30, 30))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, sidebarLayout.createSequentialGroup()
                        .addComponent(nama_logo, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)))
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(dashboard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(hitung_zakat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(sidebar, java.awt.BorderLayout.LINE_START);

        lapisan.setBackground(new java.awt.Color(242, 242, 242));
        lapisan.setPreferredSize(new java.awt.Dimension(1368, 768));
        lapisan.setLayout(new java.awt.BorderLayout());

        jPanelGradient1.setColorEnd(new java.awt.Color(213, 237, 159));
        jPanelGradient1.setColorStart(new java.awt.Color(65, 179, 162));
        jPanelGradient1.setPreferredSize(new java.awt.Dimension(2052, 70));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/user.png"))); // NOI18N
        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel1MouseClicked(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Calibri", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Dashboard");

        javax.swing.GroupLayout jPanelGradient1Layout = new javax.swing.GroupLayout(jPanelGradient1);
        jPanelGradient1.setLayout(jPanelGradient1Layout);
        jPanelGradient1Layout.setHorizontalGroup(
            jPanelGradient1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelGradient1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 1057, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(55, 55, 55))
        );
        jPanelGradient1Layout.setVerticalGroup(
            jPanelGradient1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelGradient1Layout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addGroup(jPanelGradient1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        lapisan.add(jPanelGradient1, java.awt.BorderLayout.PAGE_START);

        dasar.setBackground(new java.awt.Color(242, 242, 242));

        menu.setBackground(new java.awt.Color(255, 255, 255));
        menu.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout dasarLayout = new javax.swing.GroupLayout(dasar);
        dasar.setLayout(dasarLayout);
        dasarLayout.setHorizontalGroup(
            dasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, dasarLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(menu, javax.swing.GroupLayout.DEFAULT_SIZE, 1291, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );
        dasarLayout.setVerticalGroup(
            dasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dasarLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(menu, javax.swing.GroupLayout.DEFAULT_SIZE, 870, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );

        lapisan.add(dasar, java.awt.BorderLayout.CENTER);

        getContentPane().add(lapisan, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void nama_dashboardMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_dashboardMouseClicked
        // TODO add your handling code here:
        dashboard.setBackground(new Color(243, 254, 184));
        color_dashboard.setBackground(new Color(213, 171, 85));

        JOptionPane.showMessageDialog(null, "Anda Masuk Halaman Dashboard Admin");
        menu.removeAll();
        menu.add(new view_dashboard_admin());
        menu.repaint();
        menu.revalidate();
    }//GEN-LAST:event_nama_dashboardMouseClicked

    private void nama_dashboardMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_dashboardMouseEntered
        // TODO add your handling code here:
        dashboard.setBackground(new Color(243, 254, 184));
        color_dashboard.setBackground(new Color(213, 171, 85));
    }//GEN-LAST:event_nama_dashboardMouseEntered

    private void nama_dashboardMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_dashboardMouseExited
        // TODO add your handling code here:
        dashboard.setBackground(new Color(243, 254, 184));
        color_dashboard.setBackground(new Color(243, 254, 184));
    }//GEN-LAST:event_nama_dashboardMouseExited

    private void dashboardMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardMouseEntered
        // TODO add your handling code here:
        dashboard.setBackground(new Color(243, 254, 184));
        color_dashboard.setBackground(new Color(213, 171, 85));
    }//GEN-LAST:event_dashboardMouseEntered

    private void nama_hitung_zakatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_hitung_zakatMouseClicked
        // TODO add your handling code here:
        toggleDropdown();
    }//GEN-LAST:event_nama_hitung_zakatMouseClicked

    private void nama_hitung_zakatMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_hitung_zakatMouseEntered
        // TODO add your handling code here:
        hitung_zakat.setBackground(new Color(243, 254, 184));
        color_hitung_zakat.setBackground(new Color(213, 171, 85));
    }//GEN-LAST:event_nama_hitung_zakatMouseEntered

    private void nama_hitung_zakatMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_hitung_zakatMouseExited
        // TODO add your handling code here:
        hitung_zakat.setBackground(new Color(243, 254, 184));
        color_hitung_zakat.setBackground(new Color(243, 254, 184));
    }//GEN-LAST:event_nama_hitung_zakatMouseExited

    private void nama_zakat_fitrahMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_zakat_fitrahMouseClicked
        // TODO add your handling code here:
        zakat_fitrah.setBackground(new Color(243, 254, 184));
        color_zakat_fitrah.setBackground(new Color(213, 171, 85));
        toggleDropdownFitrah();

    }//GEN-LAST:event_nama_zakat_fitrahMouseClicked

    private void nama_zakat_fitrahMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_zakat_fitrahMouseEntered
        // TODO add your handling code here:
        zakat_fitrah.setBackground(new Color(243, 254, 184));
        color_zakat_fitrah.setBackground(new Color(213, 171, 85));
    }//GEN-LAST:event_nama_zakat_fitrahMouseEntered

    private void nama_zakat_fitrahMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_zakat_fitrahMouseExited
        // TODO add your handling code here:
        zakat_fitrah.setBackground(new Color(243, 254, 184));
        color_zakat_fitrah.setBackground(new Color(243, 254, 184));
    }//GEN-LAST:event_nama_zakat_fitrahMouseExited

    private void nama_berasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_berasMouseClicked
        // TODO add your handling code here:
        beras.setBackground(new Color(243, 254, 184));
        color_beras.setBackground(new Color(213, 171, 85));
        JOptionPane.showMessageDialog(null, "Anda Masuk Halaman Zakat Fitrah");
        menu.removeAll();
        menu.add(new view.view_zakat_fitrah());
        menu.repaint();
        menu.revalidate();
    }//GEN-LAST:event_nama_berasMouseClicked

    private void nama_berasMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_berasMouseEntered
        // TODO add your handling code here:
        beras.setBackground(new Color(243, 254, 184));
        color_beras.setBackground(new Color(213, 171, 85));
    }//GEN-LAST:event_nama_berasMouseEntered

    private void nama_berasMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_berasMouseExited
        // TODO add your handling code here:
        beras.setBackground(new Color(243, 254, 184));
        color_beras.setBackground(new Color(243, 254, 184));
    }//GEN-LAST:event_nama_berasMouseExited

    private void nama_zakat_malMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_zakat_malMouseClicked
        // TODO add your handling code here:
        zakat_mal.setBackground(new Color(243, 254, 184));
        color_zakat_mal.setBackground(new Color(213, 171, 85));
        toggleDropdownMal();
    }//GEN-LAST:event_nama_zakat_malMouseClicked

    private void nama_zakat_malMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_zakat_malMouseEntered
        // TODO add your handling code here:
        zakat_mal.setBackground(new Color(243, 254, 184));
        color_zakat_mal.setBackground(new Color(213, 171, 85));
    }//GEN-LAST:event_nama_zakat_malMouseEntered

    private void nama_zakat_malMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_zakat_malMouseExited
        // TODO add your handling code here:
        zakat_mal.setBackground(new Color(243, 254, 184));
        color_zakat_mal.setBackground(new Color(243, 254, 184));
    }//GEN-LAST:event_nama_zakat_malMouseExited

    private void nama_nisab_emasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_emasMouseClicked
        // TODO add your handling code here:
        nisab_emas.setBackground(new Color(243, 254, 184));
        color_nisab_emas.setBackground(new Color(213, 171, 85));
        toggleDropdownNisabEmas();
    }//GEN-LAST:event_nama_nisab_emasMouseClicked

    private void nama_nisab_emasMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_emasMouseEntered
        // TODO add your handling code here:
        nisab_emas.setBackground(new Color(243, 254, 184));
        color_nisab_emas.setBackground(new Color(213, 171, 85));
    }//GEN-LAST:event_nama_nisab_emasMouseEntered

    private void nama_nisab_emasMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_emasMouseExited
        // TODO add your handling code here:
        nisab_emas.setBackground(new Color(243, 254, 184));
        color_nisab_emas.setBackground(new Color(243, 254, 184));
    }//GEN-LAST:event_nama_nisab_emasMouseExited

    private void nama_nisab_hewanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_hewanMouseClicked
        // TODO add your handling code here:
        nisab_hewan.setBackground(new Color(243, 254, 184));
        color_nisab_hewan.setBackground(new Color(213, 171, 85));
        toggleDropdownNisabHewan();

    }//GEN-LAST:event_nama_nisab_hewanMouseClicked

    private void nama_nisab_hewanMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_hewanMouseEntered
        // TODO add your handling code here:
        nisab_emas.setBackground(new Color(243, 254, 184));
        color_nisab_hewan.setBackground(new Color(213, 171, 85));
    }//GEN-LAST:event_nama_nisab_hewanMouseEntered

    private void nama_nisab_hewanMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_hewanMouseExited
        // TODO add your handling code here:
        nisab_hewan.setBackground(new Color(243, 254, 184));
        color_nisab_hewan.setBackground(new Color(243, 254, 184));
    }//GEN-LAST:event_nama_nisab_hewanMouseExited

    private void nama_about_usMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_about_usMouseClicked
        // TODO add your handling code here:
        history.setBackground(new Color(243, 254, 184));
        color_about_us.setBackground(new Color(213, 171, 85));

    }//GEN-LAST:event_nama_about_usMouseClicked

    private void nama_about_usMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_about_usMouseEntered
        // TODO add your handling code here:
        history.setBackground(new Color(243, 254, 184));
        color_about_us.setBackground(new Color(213, 171, 85));
    }//GEN-LAST:event_nama_about_usMouseEntered

    private void nama_about_usMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_about_usMouseExited
        // TODO add your handling code here:
        history.setBackground(new Color(243, 254, 184));
        color_about_us.setBackground(new Color(243, 254, 184));
    }//GEN-LAST:event_nama_about_usMouseExited

    private void hitung_zakatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_hitung_zakatMouseClicked
        // TODO add your handling code here:
        toggleDropdown(); // Toggle dropdown when clicked

    }//GEN-LAST:event_hitung_zakatMouseClicked

    private void zakat_fitrahMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_zakat_fitrahMouseClicked
        // TODO add your handling code here:
        toggleDropdownFitrah();
    }//GEN-LAST:event_zakat_fitrahMouseClicked

    private void zakat_malMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_zakat_malMouseClicked
        // TODO add your handling code here:
        toggleDropdownMal();
    }//GEN-LAST:event_zakat_malMouseClicked

    private void nama_nisab_pertanianMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanianMouseClicked
        // TODO add your handling code here:
        toggleDropdownNisabPertanian();
    }//GEN-LAST:event_nama_nisab_pertanianMouseClicked

    private void nama_nisab_pertanianMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanianMouseEntered
        // TODO add your handling code here:
        nisab_pertanian.setBackground(new Color(243, 254, 184));
        color_nisab_pertanian.setBackground(new Color(213, 171, 85));
    }//GEN-LAST:event_nama_nisab_pertanianMouseEntered

    private void nama_nisab_pertanianMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanianMouseExited
        // TODO add your handling code here:
        nisab_pertanian.setBackground(new Color(243, 254, 184));
        color_nisab_pertanian.setBackground(new Color(243, 254, 184));
    }//GEN-LAST:event_nama_nisab_pertanianMouseExited

    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseClicked
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(null, "Anda Masuk Halaman Akun Anda");
        info_user akun = new info_user();
        akun.show();
    }//GEN-LAST:event_jLabel1MouseClicked

    private void nama_nisab_pertanian1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanian1MouseClicked
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(null, "Anda Masuk Halaman Zakat Emas dan Perak");
        menu.removeAll();
        menu.add(new view.view_zakat_emasperak());
        menu.repaint();
        menu.revalidate();
    }//GEN-LAST:event_nama_nisab_pertanian1MouseClicked

    private void nama_nisab_pertanian1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanian1MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_nama_nisab_pertanian1MouseEntered

    private void nama_nisab_pertanian1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanian1MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_nama_nisab_pertanian1MouseExited

    private void nama_nisab_pertanian2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanian2MouseClicked
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(null, "Anda Masuk Halaman Zakat Penghasilan");
        menu.removeAll();
        menu.add(new view.view_zakat_penghasilan());
        menu.repaint();
        menu.revalidate();
    }//GEN-LAST:event_nama_nisab_pertanian2MouseClicked

    private void nama_nisab_pertanian2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanian2MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_nama_nisab_pertanian2MouseEntered

    private void nama_nisab_pertanian2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanian2MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_nama_nisab_pertanian2MouseExited

    private void nama_nisab_pertanian3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanian3MouseClicked
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(null, "Anda Masuk Halaman Zakat Perdagangan");
        menu.removeAll();
        menu.add(new view.view_zakat_perdagangan());
        menu.repaint();
        menu.revalidate();
    }//GEN-LAST:event_nama_nisab_pertanian3MouseClicked

    private void nama_nisab_pertanian3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanian3MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_nama_nisab_pertanian3MouseEntered

    private void nama_nisab_pertanian3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanian3MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_nama_nisab_pertanian3MouseExited

    private void nisab_emasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nisab_emasMouseClicked
        // TODO add your handling code here:
        toggleDropdownNisabEmas();
    }//GEN-LAST:event_nisab_emasMouseClicked

    private void nama_nisab_hewan1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_hewan1MouseClicked
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(null, "Anda Masuk Halaman Zakat Peternakan");
        menu.removeAll();
        menu.add(new view.view_zakat_peternakan());
        menu.repaint();
        menu.revalidate();
    }//GEN-LAST:event_nama_nisab_hewan1MouseClicked

    private void nama_nisab_hewan1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_hewan1MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_nama_nisab_hewan1MouseEntered

    private void nama_nisab_hewan1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_hewan1MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_nama_nisab_hewan1MouseExited

    private void nama_nisab_pertanian4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanian4MouseClicked
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(null, "Anda Masuk Halaman Zakat Gandum");
        menu.removeAll();
        menu.add(new view.view_zakat_gandum());
        menu.repaint();
        menu.revalidate();
    }//GEN-LAST:event_nama_nisab_pertanian4MouseClicked

    private void nama_nisab_pertanian4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanian4MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_nama_nisab_pertanian4MouseEntered

    private void nama_nisab_pertanian4MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanian4MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_nama_nisab_pertanian4MouseExited

    private void nama_nisab_pertanian5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanian5MouseClicked
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(null, "Anda Masuk Halaman Zakat Kurma dan Anggur");
        menu.removeAll();
        menu.add(new view.view_zakat_kurma_anggur());
        menu.repaint();
        menu.revalidate();
    }//GEN-LAST:event_nama_nisab_pertanian5MouseClicked

    private void nama_nisab_pertanian5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanian5MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_nama_nisab_pertanian5MouseEntered

    private void nama_nisab_pertanian5MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_nisab_pertanian5MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_nama_nisab_pertanian5MouseExited

    private void nama_about_us1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_about_us1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_nama_about_us1MouseClicked

    private void nama_about_us1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_about_us1MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_nama_about_us1MouseEntered

    private void nama_about_us1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nama_about_us1MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_nama_about_us1MouseExited

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(home_admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(home_admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(home_admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(home_admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new home_admin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel about_us1;
    private javax.swing.JPanel beras;
    private javax.swing.JPanel color_about_us;
    private javax.swing.JPanel color_about_us1;
    private javax.swing.JPanel color_beras;
    private javax.swing.JPanel color_dashboard;
    private javax.swing.JPanel color_hitung_zakat;
    private javax.swing.JPanel color_nisab_emas;
    private javax.swing.JPanel color_nisab_hewan;
    private javax.swing.JPanel color_nisab_hewan1;
    private javax.swing.JPanel color_nisab_pertanian;
    private javax.swing.JPanel color_nisab_pertanian1;
    private javax.swing.JPanel color_nisab_pertanian2;
    private javax.swing.JPanel color_nisab_pertanian3;
    private javax.swing.JPanel color_nisab_pertanian4;
    private javax.swing.JPanel color_nisab_pertanian5;
    private javax.swing.JPanel color_zakat_fitrah;
    private javax.swing.JPanel color_zakat_mal;
    private javax.swing.JPanel dasar;
    private javax.swing.JPanel dashboard;
    private javax.swing.JPanel history;
    private javax.swing.JPanel hitung_zakat;
    private javax.swing.JLabel icon_about_us;
    private javax.swing.JLabel icon_about_us1;
    private javax.swing.JLabel icon_beras;
    private javax.swing.JLabel icon_dashboard;
    private javax.swing.JLabel icon_hitung_zakat;
    private javax.swing.JLabel icon_nisab_emas;
    private javax.swing.JLabel icon_nisab_hewan;
    private javax.swing.JLabel icon_nisab_hewan1;
    private javax.swing.JLabel icon_nisab_pertanian;
    private javax.swing.JLabel icon_nisab_pertanian1;
    private javax.swing.JLabel icon_nisab_pertanian2;
    private javax.swing.JLabel icon_nisab_pertanian3;
    private javax.swing.JLabel icon_nisab_pertanian4;
    private javax.swing.JLabel icon_nisab_pertanian5;
    private javax.swing.JLabel icon_zakat_fitrah;
    private javax.swing.JLabel icon_zakat_mal;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private panelgradient.jPanelGradient jPanelGradient1;
    private javax.swing.JPanel lapisan;
    private javax.swing.JLabel logo;
    private javax.swing.JPanel menu;
    private javax.swing.JLabel nama_about_us;
    private javax.swing.JLabel nama_about_us1;
    private javax.swing.JLabel nama_beras;
    private javax.swing.JLabel nama_dashboard;
    private javax.swing.JLabel nama_hitung_zakat;
    private javax.swing.JLabel nama_logo;
    private javax.swing.JLabel nama_nisab_emas;
    private javax.swing.JLabel nama_nisab_hewan;
    private javax.swing.JLabel nama_nisab_hewan1;
    private javax.swing.JLabel nama_nisab_pertanian;
    private javax.swing.JLabel nama_nisab_pertanian1;
    private javax.swing.JLabel nama_nisab_pertanian2;
    private javax.swing.JLabel nama_nisab_pertanian3;
    private javax.swing.JLabel nama_nisab_pertanian4;
    private javax.swing.JLabel nama_nisab_pertanian5;
    private javax.swing.JLabel nama_zakat_fitrah;
    private javax.swing.JLabel nama_zakat_mal;
    private javax.swing.JPanel nisab_emas;
    private javax.swing.JPanel nisab_hewan;
    private javax.swing.JPanel nisab_pertanian;
    private javax.swing.JPanel sidebar;
    private javax.swing.JPanel zakat_emasperak;
    private javax.swing.JPanel zakat_fitrah;
    private javax.swing.JPanel zakat_gandum;
    private javax.swing.JPanel zakat_kurmaanggur;
    private javax.swing.JPanel zakat_mal;
    private javax.swing.JPanel zakat_penghasilan;
    private javax.swing.JPanel zakat_perdagangan;
    private javax.swing.JPanel zakat_peternakan;
    // End of variables declaration//GEN-END:variables
}
